package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitHeightDotted20: ImageVector
    get() {
        if (_ArrowAutofitHeightDotted20 != null) {
            return _ArrowAutofitHeightDotted20!!
        }
        _ArrowAutofitHeightDotted20 = ImageVector.Builder(
            name = "ArrowAutofitHeightDotted20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.71f, 5.23f)
                lineToRelative(-1.46f, -1.51f)
                lineToRelative(-1.46f, 1.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, -1.04f)
                lineToRelative(1.82f, -1.88f)
                arcToRelative(1f, 1f, 0f, false, true, 1.44f, 0f)
                lineToRelative(1.82f, 1.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, 1.04f)
                close()
                moveToRelative(0f, 9.54f)
                lineToRelative(-1.46f, 1.51f)
                lineToRelative(-1.46f, -1.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, 1.04f)
                lineToRelative(1.82f, 1.88f)
                arcToRelative(1f, 1f, 0f, false, false, 1.44f, 0f)
                lineToRelative(1.82f, -1.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.08f, -1.04f)
                close()
                moveTo(14.25f, 12f)
                curveToRelative(0.42f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0.75f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.5f)
                close()
                moveTo(14.25f, 8f)
                curveToRelative(0.42f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
                moveTo(5f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _ArrowAutofitHeightDotted20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitHeightDotted20: ImageVector? = null
