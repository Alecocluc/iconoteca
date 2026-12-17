package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSupport20: ImageVector
    get() {
        if (_PersonSupport20 != null) {
            return _PersonSupport20!!
        }
        _PersonSupport20 = ImageVector.Builder(
            name = "PersonSupport20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 14.5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -1.84f)
                arcToRelative(6f, 6f, 0f, true, true, 7.98f, -6.16f)
                curveToRelative(0.02f, 0.28f, -0.2f, 0.5f, -0.48f, 0.5f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.52f, -0.5f)
                arcToRelative(5f, 5f, 0f, true, false, -6.8f, 5.16f)
                arcTo(2f, 2f, 0f, true, true, 10f, 14.5f)
                close()
                moveTo(5f, 12f)
                horizontalLineToRelative(0.1f)
                arcToRelative(7.01f, 7.01f, 0f, false, false, 2.03f, 1.39f)
                arcTo(3f, 3f, 0f, false, false, 12.96f, 12f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 1.7f, -0.83f, 2.97f, -2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, true, 10f, 19f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                close()
                moveToRelative(9f, -5f)
                arcToRelative(4f, 4f, 0f, false, true, -1.87f, 3.39f)
                arcToRelative(3f, 3f, 0f, false, false, -4.26f, 0f)
                arcTo(4.01f, 4.01f, 0f, false, true, 6f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                close()
            }
        }.build()
        return _PersonSupport20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSupport20: ImageVector? = null
