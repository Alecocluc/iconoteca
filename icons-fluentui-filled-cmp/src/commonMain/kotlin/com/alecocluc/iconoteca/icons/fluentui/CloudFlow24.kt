package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudFlow24: ImageVector
    get() {
        if (_CloudFlow24 != null) {
            return _CloudFlow24!!
        }
        _CloudFlow24 = ImageVector.Builder(
            name = "CloudFlow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, -5.92f, 5.02f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 16f)
                horizontalLineToRelative(6.68f)
                lineToRelative(0.13f, -0.5f)
                arcToRelative(3f, 3f, 0f, false, true, 2.49f, -2.22f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 6.15f, -1.13f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.03f, -5.13f)
                arcTo(6f, 6f, 0f, false, false, 12f, 2f)
                close()
                moveToRelative(7.25f, 11.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(-3.03f, 2.25f)
                horizontalLineToRelative(0.47f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -0.14f, -1.5f)
                horizontalLineToRelative(-0.33f)
                arcToRelative(2f, 2f, 0f, false, false, -1.94f, 1.5f)
                lineToRelative(-1.01f, 3.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.49f, 0.37f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, -0.28f, 1.5f)
                horizontalLineToRelative(1.08f)
                arcToRelative(2f, 2f, 0f, false, false, 1.94f, -1.5f)
                lineToRelative(1.01f, -3.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, -0.37f)
                close()
                moveTo(8f, 20.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
            }
        }.build()
        return _CloudFlow24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudFlow24: ImageVector? = null
