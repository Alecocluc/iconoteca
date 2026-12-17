package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Location20: ImageVector
    get() {
        if (_Location20 != null) {
            return _Location20!!
        }
        _Location20 = ImageVector.Builder(
            name = "Location20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.05f, 4.05f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 9.9f)
                lineToRelative(-1.13f, 1.12f)
                lineToRelative(-2.43f, 2.37f)
                arcToRelative(2f, 2f, 0f, false, true, -2.64f, 0.12f)
                lineToRelative(-0.14f, -0.12f)
                lineToRelative(-2.04f, -1.99f)
                lineToRelative(-1.52f, -1.5f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -9.9f)
                close()
                moveToRelative(9.2f, 0.7f)
                arcToRelative(6f, 6f, 0f, false, false, -8.67f, 8.32f)
                lineToRelative(0.17f, 0.18f)
                lineToRelative(0.58f, 0.57f)
                lineToRelative(2.98f, 2.9f)
                lineToRelative(0.09f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.2f, 0f)
                lineToRelative(0.1f, -0.08f)
                lineToRelative(2.22f, -2.17f)
                lineToRelative(1.32f, -1.3f)
                lineToRelative(0.18f, -0.18f)
                arcToRelative(6f, 6f, 0f, false, false, -0.18f, -8.31f)
                close()
                moveTo(10f, 6.26f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _Location20!!
    }

@Suppress("ObjectPropertyName")
private var _Location20: ImageVector? = null
