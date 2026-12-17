package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShiftsAvailability24: ImageVector
    get() {
        if (_ShiftsAvailability24 != null) {
            return _ShiftsAvailability24!!
        }
        _ShiftsAvailability24 = ImageVector.Builder(
            name = "ShiftsAvailability24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -0.48f, 12.98f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 6.96f, -6.96f)
                arcTo(6.5f, 6.5f, 0f, false, false, 8.5f, 2f)
                close()
                moveToRelative(2.78f, 5.78f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(0.97f, 0.97f)
                lineToRelative(2.47f, -2.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                close()
                moveTo(9f, 15.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -13f, 0f)
                close()
                moveToRelative(4.22f, -2.26f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(1.22f, 1.2f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.22f, -1.22f)
                lineToRelative(1.21f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.07f, -1.06f)
                lineToRelative(-1.22f, -1.22f)
                lineToRelative(1.21f, -1.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.05f, -1.07f)
                lineToRelative(-1.22f, 1.21f)
                lineToRelative(-1.22f, -1.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                close()
            }
        }.build()
        return _ShiftsAvailability24!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsAvailability24: ImageVector? = null
