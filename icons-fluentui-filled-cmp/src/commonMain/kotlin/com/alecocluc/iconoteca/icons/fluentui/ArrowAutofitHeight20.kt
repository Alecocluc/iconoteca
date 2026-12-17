package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitHeight20: ImageVector
    get() {
        if (_ArrowAutofitHeight20 != null) {
            return _ArrowAutofitHeight20!!
        }
        _ArrowAutofitHeight20 = ImageVector.Builder(
            name = "ArrowAutofitHeight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15f, 4.5f)
                lineToRelative(0.71f, 0.73f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16.8f, 4.2f)
                lineToRelative(-1.82f, -1.88f)
                arcToRelative(1f, 1f, 0f, false, false, -1.44f, 0f)
                lineToRelative(-1.82f, 1.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.08f, 1.04f)
                lineToRelative(0.71f, -0.74f)
                verticalLineToRelative(2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.5f)
                close()
                moveTo(3f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(12.71f, 9.77f)
                lineToRelative(-0.7f, 0.73f)
                verticalLineToRelative(-2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(2.76f)
                lineToRelative(-0.72f, -0.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 1.04f)
                lineToRelative(1.82f, 1.88f)
                arcToRelative(1f, 1f, 0f, false, false, 1.44f, 0f)
                lineToRelative(1.82f, -1.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, -1.04f)
                close()
            }
        }.build()
        return _ArrowAutofitHeight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitHeight20: ImageVector? = null
