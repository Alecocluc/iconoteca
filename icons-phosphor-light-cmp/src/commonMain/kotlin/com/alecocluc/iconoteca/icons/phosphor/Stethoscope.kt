package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Stethoscope: ImageVector
    get() {
        if (_Stethoscope != null) {
            return _Stethoscope!!
        }
        _Stethoscope = ImageVector.Builder(
            name = "Stethoscope",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 152f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 210f, 152f)
                close()
                moveToRelative(-4.35f, 37.58f)
                arcTo(46.05f, 46.05f, 0f, false, true, 160f, 230f)
                horizontalLineTo(136f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, -46f, -46f)
                verticalLineTo(141.71f)
                arcTo(62f, 62f, 0f, false, true, 34f, 80f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 48f, 26f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(80f)
                arcToRelative(50f, 50f, 0f, false, false, 50f, 50f)
                horizontalLineToRelative(0.67f)
                curveToRelative(27.2f, -0.36f, 49.33f, -23.16f, 49.33f, -50.83f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(16f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineTo(79.17f)
                curveToRelative(0f, 32.43f, -24.68f, 59.44f, -56f, 62.52f)
                verticalLineTo(184f)
                arcToRelative(34f, 34f, 0f, false, false, 34f, 34f)
                horizontalLineToRelative(24f)
                arcToRelative(34.05f, 34.05f, 0f, false, false, 33.56f, -28.56f)
                arcToRelative(38f, 38f, 0f, true, true, 12.09f, 0.14f)
                close()
                moveTo(226f, 152f)
                arcToRelative(26f, 26f, 0f, true, false, -26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 226f, 152f)
                close()
            }
        }.build()
        return _Stethoscope!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope: ImageVector? = null
