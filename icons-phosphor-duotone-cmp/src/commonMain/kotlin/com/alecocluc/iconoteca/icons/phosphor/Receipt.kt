package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Receipt: ImageVector
    get() {
        if (_Receipt != null) {
            return _Receipt!!
        }
        _Receipt = ImageVector.Builder(
            name = "Receipt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(208f)
                lineToRelative(-32f, -16f)
                lineToRelative(-32f, 16f)
                lineToRelative(-32f, -16f)
                lineTo(96f, 208f)
                lineTo(64f, 192f)
                lineTo(32f, 208f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(72f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 72f, 104f)
                close()
                moveToRelative(8f, 40f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(232f, 56f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -11.58f, 7.15f)
                lineTo(192f, 200.94f)
                lineToRelative(-28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(128f, 200.94f)
                lineTo(99.58f, 215.15f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(64f, 200.94f)
                lineTo(35.58f, 215.15f)
                arcTo(8f, 8f, 0f, false, true, 24f, 208f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(40f)
                verticalLineTo(195.06f)
                lineToRelative(20.42f, -10.22f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 0f)
                lineTo(96f, 199.06f)
                lineToRelative(28.42f, -14.22f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 0f)
                lineTo(160f, 199.06f)
                lineToRelative(28.42f, -14.22f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 0f)
                lineTo(216f, 195.06f)
                close()
            }
        }.build()
        return _Receipt!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt: ImageVector? = null
