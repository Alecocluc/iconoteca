package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WarningOctagon: ImageVector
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
                moveTo(227.31f, 80.23f)
                lineTo(175.77f, 28.69f)
                arcTo(16.13f, 16.13f, 0f, false, false, 164.45f, 24f)
                horizontalLineTo(91.55f)
                arcToRelative(16.13f, 16.13f, 0f, false, false, -11.32f, 4.69f)
                lineTo(28.69f, 80.23f)
                arcTo(16.13f, 16.13f, 0f, false, false, 24f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(16.13f, 16.13f, 0f, false, false, 4.69f, 11.32f)
                lineToRelative(51.54f, 51.54f)
                arcTo(16.13f, 16.13f, 0f, false, false, 91.55f, 232f)
                horizontalLineToRelative(72.9f)
                arcToRelative(16.13f, 16.13f, 0f, false, false, 11.32f, -4.69f)
                lineToRelative(51.54f, -51.54f)
                arcTo(16.13f, 16.13f, 0f, false, false, 232f, 164.45f)
                verticalLineTo(91.55f)
                arcTo(16.13f, 16.13f, 0f, false, false, 227.31f, 80.23f)
                close()
                moveTo(120f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, 104f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 184f)
                close()
            }
        }.build()
        return _WarningOctagon!!
    }

@Suppress("ObjectPropertyName")
private var _WarningOctagon: ImageVector? = null
