package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CubeTransparent: ImageVector
    get() {
        if (_CubeTransparent != null) {
            return _CubeTransparent!!
        }
        _CubeTransparent = ImageVector.Builder(
            name = "CubeTransparent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.24f, 91.75f)
                lineTo(164f, 35.56f)
                arcTo(5.93f, 5.93f, 0f, false, false, 160f, 34f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 1.76f, 4.25f)
                lineToRelative(56f, 56f)
                arcTo(6f, 6f, 0f, false, false, 96f, 222f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(96f)
                arcTo(6f, 6f, 0f, false, false, 220.24f, 91.75f)
                close()
                moveTo(166f, 54.48f)
                lineTo(201.52f, 90f)
                horizontalLineTo(166f)
                close()
                moveToRelative(-76f, 147f)
                lineTo(54.48f, 166f)
                horizontalLineTo(90f)
                close()
                moveTo(90f, 154f)
                horizontalLineTo(46f)
                verticalLineTo(54.48f)
                lineToRelative(44f, 44f)
                close()
                moveTo(54.48f, 46f)
                horizontalLineTo(154f)
                verticalLineTo(90f)
                horizontalLineTo(98.48f)
                close()
                moveTo(154f, 102f)
                verticalLineToRelative(52f)
                horizontalLineTo(102f)
                verticalLineTo(102f)
                close()
                moveTo(102f, 210f)
                verticalLineTo(166f)
                horizontalLineToRelative(55.52f)
                lineToRelative(44f, 44f)
                close()
                moveToRelative(108f, -8.48f)
                lineToRelative(-44f, -44f)
                verticalLineTo(102f)
                horizontalLineToRelative(44f)
                close()
            }
        }.build()
        return _CubeTransparent!!
    }

@Suppress("ObjectPropertyName")
private var _CubeTransparent: ImageVector? = null
