package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PersonArmsSpread: ImageVector
    get() {
        if (_PersonArmsSpread != null) {
            return _PersonArmsSpread!!
        }
        _PersonArmsSpread = ImageVector.Builder(
            name = "PersonArmsSpread",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 70f)
                arcTo(30f, 30f, 0f, true, false, 98f, 40f)
                arcTo(30f, 30f, 0f, false, false, 128f, 70f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 22f)
                close()
                moveTo(229.55f, 88.14f)
                arcTo(17.66f, 17.66f, 0f, false, false, 212f, 74f)
                horizontalLineTo(44f)
                arcToRelative(18f, 18f, 0f, false, false, -7.55f, 34.34f)
                lineToRelative(0.1f, 0f)
                lineToRelative(52.32f, 23f)
                lineToRelative(-21.44f, 81.5f)
                arcTo(18f, 18f, 0f, false, false, 84f, 238f)
                arcToRelative(18.07f, 18.07f, 0f, false, false, 16.19f, -10.14f)
                lineTo(128f, 180f)
                lineToRelative(27.81f, 47.91f)
                arcToRelative(18f, 18f, 0f, false, false, 32.73f, -14.94f)
                lineToRelative(-21.44f, -81.5f)
                lineToRelative(52.32f, -23f)
                lineToRelative(0.1f, 0f)
                arcTo(17.66f, 17.66f, 0f, false, false, 229.55f, 88.14f)
                close()
                moveToRelative(-15f, 9.29f)
                lineToRelative(-56.95f, 25.08f)
                arcToRelative(6f, 6f, 0f, false, false, -3.39f, 7f)
                lineToRelative(22.87f, 86.93f)
                arcToRelative(7.66f, 7.66f, 0f, false, false, 0.37f, 1f)
                arcToRelative(6f, 6f, 0f, false, true, -10.88f, 5.07f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -0.24f, -0.48f)
                lineTo(133.19f, 165f)
                arcToRelative(6f, 6f, 0f, false, false, -10.38f, 0f)
                lineTo(89.69f, 222.05f)
                curveToRelative(-0.09f, 0.16f, -0.17f, 0.31f, -0.25f, 0.48f)
                arcToRelative(6f, 6f, 0f, false, true, -8f, 2.9f)
                arcToRelative(6f, 6f, 0f, false, true, -2.9f, -8f)
                arcToRelative(7.66f, 7.66f, 0f, false, false, 0.37f, -1f)
                lineToRelative(22.87f, -86.93f)
                arcToRelative(6f, 6f, 0f, false, false, -3.39f, -7f)
                lineTo(41.47f, 97.43f)
                arcTo(6f, 6f, 0f, false, true, 44f, 86f)
                horizontalLineTo(212f)
                arcToRelative(6f, 6f, 0f, false, true, 2.56f, 11.43f)
                close()
            }
        }.build()
        return _PersonArmsSpread!!
    }

@Suppress("ObjectPropertyName")
private var _PersonArmsSpread: ImageVector? = null
