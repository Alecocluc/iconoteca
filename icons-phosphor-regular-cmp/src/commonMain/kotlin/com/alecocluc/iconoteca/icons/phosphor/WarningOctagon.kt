package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.WarningOctagon: ImageVector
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
                moveTo(120f, 136f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(232f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(15.86f, 15.86f, 0f, false, true, -4.69f, 11.31f)
                lineToRelative(-51.55f, 51.55f)
                arcTo(15.86f, 15.86f, 0f, false, true, 164.45f, 232f)
                horizontalLineTo(91.55f)
                arcToRelative(15.86f, 15.86f, 0f, false, true, -11.31f, -4.69f)
                lineTo(28.69f, 175.76f)
                arcTo(15.86f, 15.86f, 0f, false, true, 24f, 164.45f)
                verticalLineTo(91.55f)
                arcToRelative(15.86f, 15.86f, 0f, false, true, 4.69f, -11.31f)
                lineTo(80.24f, 28.69f)
                arcTo(15.86f, 15.86f, 0f, false, true, 91.55f, 24f)
                horizontalLineToRelative(72.9f)
                arcToRelative(15.86f, 15.86f, 0f, false, true, 11.31f, 4.69f)
                lineToRelative(51.55f, 51.55f)
                arcTo(15.86f, 15.86f, 0f, false, true, 232f, 91.55f)
                close()
                moveToRelative(-16f, 0f)
                lineTo(164.45f, 40f)
                horizontalLineTo(91.55f)
                lineTo(40f, 91.55f)
                verticalLineToRelative(72.9f)
                lineTo(91.55f, 216f)
                horizontalLineToRelative(72.9f)
                lineTo(216f, 164.45f)
                close()
                moveTo(128f, 160f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128f, 160f)
                close()
            }
        }.build()
        return _WarningOctagon!!
    }

@Suppress("ObjectPropertyName")
private var _WarningOctagon: ImageVector? = null
