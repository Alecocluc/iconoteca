package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Lighthouse: ImageVector
    get() {
        if (_Lighthouse != null) {
            return _Lighthouse!!
        }
        _Lighthouse = ImageVector.Builder(
            name = "Lighthouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 82f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(18f)
                horizontalLineTo(187f)
                lineTo(182f, 55.4f)
                arcToRelative(6f, 6f, 0f, false, false, -2f, -3.88f)
                lineTo(137.11f, 13.37f)
                lineToRelative(-0.15f, -0.12f)
                arcToRelative(14f, 14f, 0f, false, false, -17.92f, 0f)
                lineToRelative(-0.15f, 0.12f)
                lineTo(76f, 51.52f)
                arcToRelative(6f, 6f, 0f, false, false, -2f, 3.88f)
                lineTo(69f, 106f)
                horizontalLineTo(54f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(67.75f)
                lineToRelative(-9.69f, 96.67f)
                arcTo(14f, 14f, 0f, false, false, 72f, 230f)
                horizontalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 13.93f, -15.36f)
                lineTo(188.25f, 118f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 208f, 82f)
                close()
                moveTo(126.77f, 22.42f)
                arcToRelative(2f, 2f, 0f, false, true, 2.46f, 0f)
                lineToRelative(31f, 27.58f)
                horizontalLineTo(95.77f)
                close()
                moveTo(85.43f, 62f)
                horizontalLineToRelative(85.14f)
                lineTo(175f, 106f)
                horizontalLineTo(134f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineTo(81f)
                close()
                moveToRelative(100f, 155.35f)
                arcTo(2f, 2f, 0f, false, true, 184f, 218f)
                horizontalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2.16f)
                lineTo(74.2f, 174f)
                horizontalLineTo(181.8f)
                lineTo(186f, 215.81f)
                arcTo(2f, 2f, 0f, false, true, 185.48f, 217.35f)
                close()
                moveTo(180.6f, 162f)
                horizontalLineTo(75.4f)
                lineToRelative(4.41f, -44f)
                horizontalLineToRelative(96.38f)
                close()
            }
        }.build()
        return _Lighthouse!!
    }

@Suppress("ObjectPropertyName")
private var _Lighthouse: ImageVector? = null
