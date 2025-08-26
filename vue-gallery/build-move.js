import fs from 'fs'
import mv from 'mv'

const srcDirPath = "dist"

const dstDirPath = "../gallery/src/main/resources/static"

fs.rmSync(dstDirPath, {recursive: true, force: true})

mv(srcDirPath, dstDirPath , {mkdirp: true}, function (err){
  console.log(err || 'complete!')
})

