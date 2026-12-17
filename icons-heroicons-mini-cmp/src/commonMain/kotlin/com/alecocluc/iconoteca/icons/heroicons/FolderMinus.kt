package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.FolderMinus: ImageVector
    get() {
        if (_FolderMinus != null) {
            return _FolderMinus!!
        }
        _FolderMinus = ImageVector.Builder(
            name = "FolderMinus",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.75f)
                curveTo(2f, 3.784f, 2.784f, 3f, 3.75f, 3f)
                horizontalLineToRelative(4.836f)
                curveToRelative(0.464f, 0f, 0.909f, 0.184f, 1.237f, 0.513f)
                lineToRelative(1.414f, 1.414f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.177f, 0.073f)
                horizontalLineToRelative(4.836f)
                curveToRelative(0.966f, 0f, 1.75f, 0.784f, 1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                arcTo(1.75f, 1.75f, 0f, false, true, 16.25f, 17f)
                horizontalLineTo(3.75f)
                arcTo(1.75f, 1.75f, 0f, false, true, 2f, 15.25f)
                verticalLineTo(4.75f)
                close()
                moveToRelative(10.25f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                close()
            }
        }.build()
        return _FolderMinus!!
    }

@Suppress("ObjectPropertyName")
private var _FolderMinus: ImageVector? = null
