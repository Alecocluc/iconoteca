package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Status12: ImageVector
    get() {
        if (_Status12 != null) {
            return _Status12!!
        }
        _Status12 = ImageVector.Builder(
            name = "Status12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                curveToRelative(0.28f, 0f, 0.55f, 0.02f, 0.82f, 0.07f)
                lineTo(5.88f, 2f)
                arcTo(4f, 4f, 0f, true, false, 10f, 6.13f)
                lineToRelative(0.93f, -0.94f)
                arcTo(5f, 5f, 0f, true, true, 6f, 1f)
                close()
                moveToRelative(4.44f, 0.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-2.6f, 2.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.11f, 0.19f)
                lineToRelative(-0.98f, 2.92f)
                curveToRelative(-0.15f, 0.43f, 0.26f, 0.84f, 0.7f, 0.7f)
                lineToRelative(2.91f, -0.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.2f, -0.12f)
                lineToRelative(2.58f, -2.58f)
                curveToRelative(0.75f, -0.75f, 0.75f, -1.96f, 0f, -2.7f)
                close()
                moveToRelative(-2f, 0.7f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 1.3f, 1.3f)
                lineToRelative(-2.5f, 2.5f)
                lineToRelative(-1.96f, 0.66f)
                lineToRelative(0.66f, -1.95f)
                lineToRelative(2.5f, -2.5f)
                close()
            }
        }.build()
        return _Status12!!
    }

@Suppress("ObjectPropertyName")
private var _Status12: ImageVector? = null
