package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PhoneOutgoing: ImageVector
    get() {
        if (_PhoneOutgoing != null) {
            return _PhoneOutgoing!!
        }
        _PhoneOutgoing = ImageVector.Builder(
            name = "PhoneOutgoing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(223.94f, 174.08f)
                arcTo(48.33f, 48.33f, 0f, false, true, 176f, 216f)
                arcTo(136f, 136f, 0f, false, true, 40f, 80f)
                arcTo(48.33f, 48.33f, 0f, false, true, 81.92f, 32.06f)
                arcToRelative(8f, 8f, 0f, false, true, 8.3f, 4.8f)
                lineToRelative(21.13f, 47.2f)
                arcToRelative(8f, 8f, 0f, false, true, -0.66f, 7.53f)
                lineTo(89.32f, 117f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, -0.54f, 7.81f)
                curveToRelative(8.27f, 16.93f, 25.77f, 34.22f, 42.75f, 42.41f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 7.83f, -0.59f)
                lineToRelative(25f, -21.3f)
                arcToRelative(8f, 8f, 0f, false, true, 7.59f, -0.69f)
                lineToRelative(47.16f, 21.13f)
                arcTo(8f, 8f, 0f, false, true, 223.94f, 174.08f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(154.34f, 101.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineTo(188.69f, 56f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(67.31f)
                lineToRelative(-34.34f, 34.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveToRelative(77.54f, 73.42f)
                arcTo(56.26f, 56.26f, 0f, false, true, 176f, 224f)
                curveTo(96.6f, 224f, 32f, 159.4f, 32f, 80f)
                arcTo(56.26f, 56.26f, 0f, false, true, 80.92f, 24.12f)
                arcToRelative(16f, 16f, 0f, false, true, 16.62f, 9.51f)
                lineToRelative(21.12f, 47.16f)
                lineToRelative(0f, 0.12f)
                arcTo(16f, 16f, 0f, false, true, 117.39f, 96f)
                curveToRelative(-0.18f, 0.27f, -0.37f, 0.52f, -0.57f, 0.77f)
                lineTo(96f, 121.45f)
                curveToRelative(7.49f, 15.22f, 23.41f, 31f, 38.83f, 38.51f)
                lineToRelative(24.34f, -20.71f)
                arcToRelative(8.12f, 8.12f, 0f, false, true, 0.75f, -0.56f)
                arcToRelative(15.93f, 15.93f, 0f, false, true, 15.17f, -1.4f)
                lineToRelative(0.13f, 0.06f)
                lineToRelative(47.11f, 21.11f)
                arcTo(16f, 16f, 0f, false, true, 231.88f, 175.08f)
                close()
                moveToRelative(-15.88f, -2f)
                reflectiveCurveToRelative(-0.07f, 0f, -0.11f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(-47f, -21.06f)
                lineToRelative(-24.35f, 20.72f)
                arcToRelative(8.44f, 8.44f, 0f, false, true, -0.74f, 0.56f)
                arcToRelative(16f, 16f, 0f, false, true, -15.75f, 1.14f)
                curveToRelative(-18.73f, -9.05f, -37.4f, -27.58f, -46.46f, -46.11f)
                arcToRelative(16f, 16f, 0f, false, true, 1f, -15.7f)
                arcToRelative(6.13f, 6.13f, 0f, false, true, 0.57f, -0.77f)
                lineTo(104f, 87.15f)
                lineToRelative(-21f, -47f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, 0f, -0.12f)
                arcTo(40.2f, 40.2f, 0f, false, false, 48f, 80f)
                arcTo(128.14f, 128.14f, 0f, false, false, 176f, 208f)
                arcTo(40.21f, 40.21f, 0f, false, false, 216f, 173.07f)
                close()
            }
        }.build()
        return _PhoneOutgoing!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneOutgoing: ImageVector? = null
