package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowAutofitHeightIn24: ImageVector
    get() {
        if (_ArrowAutofitHeightIn24 != null) {
            return _ArrowAutofitHeightIn24!!
        }
        _ArrowAutofitHeightIn24 = ImageVector.Builder(
            name = "ArrowAutofitHeightIn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.96f, 10.2f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-0.79f, 0.79f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.09f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.42f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                close()
                moveTo(4f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 17.5f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(15.46f, 9.8f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(0.79f, -0.79f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3.09f)
                lineToRelative(0.8f, 0.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                close()
            }
        }.build()
        return _ArrowAutofitHeightIn24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAutofitHeightIn24: ImageVector? = null
