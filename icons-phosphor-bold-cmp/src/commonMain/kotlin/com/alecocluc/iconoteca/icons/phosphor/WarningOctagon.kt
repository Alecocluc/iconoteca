package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WarningOctagon: ImageVector
    get() {
        if (_WarningOctagon != null) {
            return _WarningOctagon!!
        }
        _WarningOctagon = ImageVector.Builder(
            name = "WarningOctagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 132f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(236f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(19.86f, 19.86f, 0f, false, true, -5.86f, 14.14f)
                lineToRelative(-51.55f, 51.55f)
                arcTo(19.85f, 19.85f, 0f, false, true, 164.45f, 236f)
                horizontalLineTo(91.55f)
                arcToRelative(19.85f, 19.85f, 0f, false, true, -14.14f, -5.86f)
                lineTo(25.86f, 178.59f)
                arcTo(19.86f, 19.86f, 0f, false, true, 20f, 164.45f)
                verticalLineTo(91.55f)
                arcToRelative(19.86f, 19.86f, 0f, false, true, 5.86f, -14.14f)
                lineTo(77.41f, 25.86f)
                arcTo(19.85f, 19.85f, 0f, false, true, 91.55f, 20f)
                horizontalLineToRelative(72.9f)
                arcToRelative(19.85f, 19.85f, 0f, false, true, 14.14f, 5.86f)
                lineToRelative(51.55f, 51.55f)
                arcTo(19.86f, 19.86f, 0f, false, true, 236f, 91.55f)
                close()
                moveToRelative(-24f, 1.66f)
                lineTo(162.79f, 44f)
                horizontalLineTo(93.21f)
                lineTo(44f, 93.21f)
                verticalLineToRelative(69.58f)
                lineTo(93.21f, 212f)
                horizontalLineToRelative(69.58f)
                lineTo(212f, 162.79f)
                close()
                moveTo(128f, 156f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 156f)
                close()
            }
        }.build()
        return _WarningOctagon!!
    }

@Suppress("ObjectPropertyName")
private var _WarningOctagon: ImageVector? = null
