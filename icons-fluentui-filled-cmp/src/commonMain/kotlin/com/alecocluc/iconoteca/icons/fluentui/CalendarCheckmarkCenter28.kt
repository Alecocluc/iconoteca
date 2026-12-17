package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarCheckmarkCenter28: ImageVector
    get() {
        if (_CalendarCheckmarkCenter28 != null) {
            return _CalendarCheckmarkCenter28!!
        }
        _CalendarCheckmarkCenter28 = ImageVector.Builder(
            name = "CalendarCheckmarkCenter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 21.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(12.25f)
                close()
                moveToRelative(-5.97f, -8.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-5.47f, 5.47f)
                lineToRelative(-2.47f, -2.47f)
                lineToRelative(-0.06f, -0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 1.11f)
                lineToRelative(3f, 3f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(6f, -6f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
                moveTo(21.75f, 3f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
            }
        }.build()
        return _CalendarCheckmarkCenter28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarCheckmarkCenter28: ImageVector? = null
