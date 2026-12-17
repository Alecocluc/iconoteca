package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Airplane: ImageVector
    get() {
        if (_Airplane != null) {
            return _Airplane!!
        }
        _Airplane = ImageVector.Builder(
            name = "Airplane",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 152f)
                verticalLineToRelative(32f)
                lineToRelative(16f, 16f)
                verticalLineToRelative(32f)
                lineToRelative(-40f, -16f)
                lineTo(88f, 232f)
                verticalLineTo(200f)
                lineToRelative(16f, -16f)
                verticalLineTo(152f)
                lineTo(24f, 168f)
                verticalLineTo(136f)
                lineToRelative(80f, -40f)
                verticalLineTo(48f)
                arcToRelative(24f, 24f, 0f, false, true, 48f, 0f)
                verticalLineTo(96f)
                lineToRelative(80f, 40f)
                verticalLineToRelative(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.58f, 128.84f)
                lineTo(160f, 91.06f)
                verticalLineTo(48f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineTo(91.06f)
                lineTo(20.42f, 128.84f)
                arcTo(8f, 8f, 0f, false, false, 16f, 136f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 9.57f, 7.84f)
                lineTo(96f, 161.76f)
                verticalLineToRelative(18.93f)
                lineTo(82.34f, 194.34f)
                arcTo(8f, 8f, 0f, false, false, 80f, 200f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 11f, 7.43f)
                lineToRelative(37f, -14.81f)
                lineToRelative(37f, 14.81f)
                arcTo(8f, 8f, 0f, false, false, 176f, 232f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineTo(160f, 180.69f)
                verticalLineTo(161.76f)
                lineToRelative(70.43f, 14.08f)
                arcTo(8f, 8f, 0f, false, false, 240f, 168f)
                verticalLineTo(136f)
                arcTo(8f, 8f, 0f, false, false, 235.58f, 128.84f)
                close()
                moveTo(224f, 158.24f)
                lineToRelative(-70.43f, -14.08f)
                arcTo(8f, 8f, 0f, false, false, 144f, 152f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 2.34f, 5.66f)
                lineTo(160f, 203.31f)
                verticalLineToRelative(16.87f)
                lineToRelative(-29f, -11.61f)
                arcToRelative(8f, 8f, 0f, false, false, -5.94f, 0f)
                lineTo(96f, 220.18f)
                verticalLineTo(203.31f)
                lineToRelative(13.66f, -13.65f)
                arcTo(8f, 8f, 0f, false, false, 112f, 184f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -9.57f, -7.84f)
                lineTo(32f, 158.24f)
                verticalLineToRelative(-17.3f)
                lineToRelative(75.58f, -37.78f)
                arcTo(8f, 8f, 0f, false, false, 112f, 96f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 4.42f, 7.16f)
                lineTo(224f, 140.94f)
                close()
            }
        }.build()
        return _Airplane!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane: ImageVector? = null
