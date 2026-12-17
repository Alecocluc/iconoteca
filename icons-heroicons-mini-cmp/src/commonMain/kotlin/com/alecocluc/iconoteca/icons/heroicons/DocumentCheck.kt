package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.DocumentCheck: ImageVector
    get() {
        if (_DocumentCheck != null) {
            return _DocumentCheck!!
        }
        _DocumentCheck = ImageVector.Builder(
            name = "DocumentCheck",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(6.879f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 0.44f)
                lineToRelative(4.122f, 4.12f)
                arcTo(1.5f, 1.5f, 0f, false, true, 17f, 7.622f)
                verticalLineTo(16.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 16.5f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(10.857f, 5.691f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.214f, -0.882f)
                lineToRelative(-3.483f, 4.79f)
                lineToRelative(-1.88f, -1.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.061f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.137f, -0.089f)
                lineToRelative(4f, -5.5f)
                close()
            }
        }.build()
        return _DocumentCheck!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCheck: ImageVector? = null
