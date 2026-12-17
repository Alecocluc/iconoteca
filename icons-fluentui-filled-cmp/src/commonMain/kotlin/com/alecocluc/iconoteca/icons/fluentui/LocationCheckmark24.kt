package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationCheckmark24: ImageVector
    get() {
        if (_LocationCheckmark24 != null) {
            return _LocationCheckmark24!!
        }
        _LocationCheckmark24 = ImageVector.Builder(
            name = "LocationCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.97f, 18.05f)
                lineToRelative(1.18f, -1.18f)
                arcToRelative(8.7f, 8.7f, 0f, true, false, -12.31f, 0f)
                lineToRelative(1.1f, 1.1f)
                lineToRelative(3.5f, 3.39f)
                curveToRelative(0.86f, 0.84f, 2.25f, 0.84f, 3.12f, 0f)
                lineToRelative(3.4f, -3.31f)
                close()
                moveTo(15.22f, 7.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.13f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(1.97f, 1.97f)
                lineToRelative(4.47f, -4.47f)
                close()
            }
        }.build()
        return _LocationCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark24: ImageVector? = null
