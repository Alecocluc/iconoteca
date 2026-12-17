package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitWidthDotted20: ImageVector
    get() {
        if (_ArrowAutofitWidthDotted20 != null) {
            return _ArrowAutofitWidthDotted20!!
        }
        _ArrowAutofitWidthDotted20 = ImageVector.Builder(
            name = "ArrowAutofitWidthDotted20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.77f, 15.71f)
                lineToRelative(1.51f, -1.46f)
                lineToRelative(-1.51f, -1.46f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.04f, -1.08f)
                lineToRelative(1.89f, 1.82f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.44f)
                lineToRelative(-1.89f, 1.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, -1.08f)
                close()
                moveToRelative(-9.54f, 0f)
                lineToRelative(-1.5f, -1.46f)
                lineToRelative(1.5f, -1.46f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, -1.08f)
                lineToRelative(-1.88f, 1.82f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.44f)
                lineToRelative(1.88f, 1.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, -1.08f)
                close()
                moveTo(8f, 14.25f)
                curveToRelative(0f, 0.42f, -0.33f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.42f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveToRelative(1.75f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(2.25f, -0.75f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveTo(17f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(10f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _ArrowAutofitWidthDotted20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitWidthDotted20: ImageVector? = null
