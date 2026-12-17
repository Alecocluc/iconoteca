package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CassetteTape: ImageVector
    get() {
        if (_CassetteTape != null) {
            return _CassetteTape!!
        }
        _CassetteTape = ImageVector.Builder(
            name = "CassetteTape",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(170.4f, 171.2f)
                lineTo(192f, 200f)
                horizontalLineTo(64f)
                lineToRelative(21.6f, -28.8f)
                arcTo(8f, 8f, 0f, false, true, 92f, 168f)
                horizontalLineToRelative(72f)
                arcTo(8f, 8f, 0f, false, true, 170.4f, 171.2f)
                close()
                moveTo(176f, 88f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 176f, 88f)
                close()
                moveToRelative(-72f, 24f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 104f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 224f, 48f)
                close()
                moveTo(80f, 192f)
                lineToRelative(12f, -16f)
                horizontalLineToRelative(72f)
                lineToRelative(12f, 16f)
                close()
                moveToRelative(144f, 0f)
                horizontalLineTo(196f)
                lineToRelative(-19.2f, -25.6f)
                arcTo(16.07f, 16.07f, 0f, false, false, 164f, 160f)
                horizontalLineTo(92f)
                arcToRelative(16.07f, 16.07f, 0f, false, false, -12.8f, 6.4f)
                lineTo(60f, 192f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                horizontalLineTo(224f)
                verticalLineTo(192f)
                close()
                moveTo(176f, 80f)
                horizontalLineTo(80f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 64f)
                horizontalLineToRelative(96f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                close()
                moveTo(148.3f, 96f)
                arcToRelative(31.92f, 31.92f, 0f, false, false, 0f, 32f)
                horizontalLineTo(107.7f)
                arcToRelative(31.92f, 31.92f, 0f, false, false, 0f, -32f)
                close()
                moveTo(64f, 112f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 64f, 112f)
                close()
                moveToRelative(112f, 16f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 128f)
                close()
            }
        }.build()
        return _CassetteTape!!
    }

@Suppress("ObjectPropertyName")
private var _CassetteTape: ImageVector? = null
