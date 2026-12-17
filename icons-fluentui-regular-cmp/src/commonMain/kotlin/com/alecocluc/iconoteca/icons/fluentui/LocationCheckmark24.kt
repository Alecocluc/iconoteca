package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationCheckmark24: ImageVector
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
                moveToRelative(15.22f, 7.97f)
                lineToRelative(-4.47f, 4.47f)
                lineToRelative(-1.97f, -1.97f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.13f)
                lineToRelative(2.5f, 2.5f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                lineToRelative(5f, -5f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.13f, -0.98f)
                close()
                moveToRelative(2.94f, -3.4f)
                arcTo(8.7f, 8.7f, 0f, false, false, 5.84f, 16.88f)
                lineToRelative(1.1f, 1.1f)
                lineToRelative(3.5f, 3.39f)
                curveToRelative(0.87f, 0.84f, 2.25f, 0.84f, 3.12f, 0f)
                lineToRelative(3.41f, -3.31f)
                lineToRelative(1.19f, -1.18f)
                arcToRelative(8.7f, 8.7f, 0f, false, false, 0f, -12.31f)
                close()
                moveTo(6.9f, 5.63f)
                arcToRelative(7.2f, 7.2f, 0f, false, true, 10.2f, 10.2f)
                curveToRelative(-0.32f, 0.3f, -0.71f, 0.7f, -1.18f, 1.16f)
                lineToRelative(-3.4f, 3.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, 0f)
                lineToRelative(-3.09f, -3f)
                lineToRelative(-1.49f, -1.47f)
                arcToRelative(7.2f, 7.2f, 0f, false, true, 0f, -10.2f)
                close()
            }
        }.build()
        return _LocationCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark24: ImageVector? = null
