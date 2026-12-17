package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationDismiss24: ImageVector
    get() {
        if (_LocationDismiss24 != null) {
            return _LocationDismiss24!!
        }
        _LocationDismiss24 = ImageVector.Builder(
            name = "LocationDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.84f, 4.56f)
                arcToRelative(8.7f, 8.7f, 0f, false, true, 12.52f, 12.1f)
                lineToRelative(-0.2f, 0.21f)
                curveToRelative(-0.92f, 0.92f, -2.45f, 2.41f, -4.6f, 4.49f)
                curveToRelative(-0.87f, 0.84f, -2.25f, 0.84f, -3.12f, 0f)
                lineTo(6.59f, 17.6f)
                arcToRelative(150f, 150f, 0f, false, true, -0.75f, -0.74f)
                arcToRelative(8.7f, 8.7f, 0f, false, true, 0f, -12.31f)
                close()
                moveTo(17.1f, 5.62f)
                arcToRelative(7.2f, 7.2f, 0f, true, false, -10.2f, 10.2f)
                lineToRelative(1.7f, 1.66f)
                lineToRelative(2.88f, 2.8f)
                curveToRelative(0.29f, 0.28f, 0.75f, 0.28f, 1.04f, 0f)
                lineToRelative(2.98f, -2.89f)
                lineToRelative(1.6f, -1.58f)
                arcToRelative(7.2f, 7.2f, 0f, false, false, 0f, -10.19f)
                close()
                moveToRelative(-2.15f, 2f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.26f, 0.3f, 0.68f, 0.07f, 0.97f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-1.97f, 1.97f)
                lineToRelative(1.97f, 1.97f)
                curveToRelative(0.27f, 0.26f, 0.3f, 0.68f, 0.07f, 0.97f)
                lineToRelative(-0.07f, 0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineTo(12f, 11.78f)
                lineToRelative(-1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(1.97f, -1.97f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.08f)
                lineToRelative(0.08f, 0.08f)
                lineTo(12f, 9.66f)
                lineToRelative(1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.08f)
                close()
            }
        }.build()
        return _LocationDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationDismiss24: ImageVector? = null
