package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Branch20: ImageVector
    get() {
        if (_Branch20 != null) {
            return _Branch20!!
        }
        _Branch20 = ImageVector.Builder(
            name = "Branch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, -2.15f, 2.88f)
                arcTo(5.76f, 5.76f, 0f, false, false, 12f, 9.98f)
                arcToRelative(3f, 3f, 0f, true, true, 0.17f, 1.01f)
                arcTo(6.8f, 6.8f, 0f, false, true, 7.5f, 9f)
                verticalLineToRelative(3.05f)
                arcToRelative(3f, 3f, 0f, true, true, -1f, 0f)
                verticalLineTo(7.96f)
                arcTo(3f, 3f, 0f, true, true, 10f, 5f)
                close()
                moveTo(7f, 7f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(10f, 3f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                close()
                moveTo(7f, 17f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Branch20!!
    }

@Suppress("ObjectPropertyName")
private var _Branch20: ImageVector? = null
