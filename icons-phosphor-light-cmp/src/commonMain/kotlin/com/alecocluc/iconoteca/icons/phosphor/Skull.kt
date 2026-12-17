package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Skull: ImageVector
    get() {
        if (_Skull != null) {
            return _Skull!!
        }
        _Skull = ImageVector.Builder(
            name = "Skull",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 106f)
                arcToRelative(26f, 26f, 0f, true, false, 26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 92f, 106f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 92f, 146f)
                close()
                moveToRelative(72f, -40f)
                arcToRelative(26f, 26f, 0f, true, false, 26f, 26f)
                arcTo(26f, 26f, 0f, false, false, 164f, 106f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 164f, 146f)
                close()
                moveTo(128f, 18f)
                curveTo(71.76f, 18f, 26f, 62f, 26f, 116f)
                curveToRelative(0f, 33.77f, 18.3f, 65.31f, 48f, 83.15f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(199.15f)
                curveToRelative(29.7f, -17.84f, 48f, -49.38f, 48f, -83.15f)
                curveTo(230f, 62f, 184.24f, 18f, 128f, 18f)
                close()
                moveToRelative(45.09f, 172.44f)
                arcToRelative(6f, 6f, 0f, false, false, -3.09f, 5.25f)
                verticalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(150f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(26f)
                horizontalLineTo(118f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(26f)
                horizontalLineTo(88f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(195.69f)
                arcToRelative(6f, 6f, 0f, false, false, -3.09f, -5.25f)
                curveTo(55.21f, 175.09f, 38f, 146.56f, 38f, 116f)
                curveToRelative(0f, -47.42f, 40.37f, -86f, 90f, -86f)
                reflectiveCurveToRelative(90f, 38.58f, 90f, 86f)
                curveTo(218f, 146.56f, 200.79f, 175.09f, 173.09f, 190.44f)
                close()
            }
        }.build()
        return _Skull!!
    }

@Suppress("ObjectPropertyName")
private var _Skull: ImageVector? = null
