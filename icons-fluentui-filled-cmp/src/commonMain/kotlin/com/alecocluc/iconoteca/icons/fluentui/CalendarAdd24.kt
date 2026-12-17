package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarAdd24: ImageVector
    get() {
        if (_CalendarAdd24 != null) {
            return _CalendarAdd24!!
        }
        _CalendarAdd24 = ImageVector.Builder(
            name = "CalendarAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(21f, 8.5f)
                verticalLineToRelative(3.52f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12.02f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
                moveTo(17.5f, 14f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                lineToRelative(-0.01f, 0.09f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                lineToRelative(-0.01f, 0.09f)
                verticalLineToRelative(0.09f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                lineToRelative(0.09f, 0.01f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.59f)
                curveToRelative(0.05f, 0.2f, 0.2f, 0.36f, 0.41f, 0.4f)
                lineToRelative(0.09f, 0.01f)
                horizontalLineToRelative(0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.41f)
                lineToRelative(0.01f, -0.09f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.41f)
                lineToRelative(0.01f, -0.09f)
                verticalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.4f)
                lineTo(20.5f, 17f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.4f)
                lineTo(17.5f, 14f)
                close()
                moveToRelative(0.25f, -11f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
        }.build()
        return _CalendarAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarAdd24: ImageVector? = null
