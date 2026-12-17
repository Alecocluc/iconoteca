package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Branch16: ImageVector
    get() {
        if (_Branch16 != null) {
            return _Branch16!!
        }
        _Branch16 = ImageVector.Builder(
            name = "Branch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 1.98f)
                curveToRelative(-1.88f, -0.12f, -3.58f, -1.02f, -3.97f, -2.05f)
                arcTo(2.5f, 2.5f, 0f, true, false, 4f, 5.95f)
                verticalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(7.47f)
                arcToRelative(6.99f, 6.99f, 0f, false, false, 4.05f, 1.52f)
                arcTo(2.5f, 2.5f, 0f, true, false, 11.5f, 6f)
                close()
                moveTo(3f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(3f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(5.5f, -2.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _Branch16!!
    }

@Suppress("ObjectPropertyName")
private var _Branch16: ImageVector? = null
