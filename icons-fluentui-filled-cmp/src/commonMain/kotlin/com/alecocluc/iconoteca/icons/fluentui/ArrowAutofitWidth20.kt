package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitWidth20: ImageVector
    get() {
        if (_ArrowAutofitWidth20 != null) {
            return _ArrowAutofitWidth20!!
        }
        _ArrowAutofitWidth20 = ImageVector.Builder(
            name = "ArrowAutofitWidth20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.5f, 15f)
                lineToRelative(-0.73f, 0.71f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.04f, 1.08f)
                lineToRelative(1.89f, -1.82f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.44f)
                lineToRelative(-1.89f, -1.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, 1.08f)
                lineToRelative(0.74f, 0.71f)
                horizontalLineToRelative(-2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.75f)
                close()
                moveTo(15f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                close()
                moveTo(5.23f, 15.71f)
                lineToRelative(-0.73f, -0.7f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineTo(4.5f)
                lineToRelative(0.73f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, -1.08f)
                lineToRelative(-1.88f, 1.82f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.44f)
                lineToRelative(1.88f, 1.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, -1.08f)
                close()
            }
        }.build()
        return _ArrowAutofitWidth20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitWidth20: ImageVector? = null
