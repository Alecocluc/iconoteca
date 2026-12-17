package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DecimalArrowLeft24: ImageVector
    get() {
        if (_DecimalArrowLeft24 != null) {
            return _DecimalArrowLeft24!!
        }
        _DecimalArrowLeft24 = ImageVector.Builder(
            name = "DecimalArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
                moveToRelative(1.5f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(4f)
                close()
                moveTo(5f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(19.5f, 7f)
                verticalLineToRelative(4f)
                lineToRelative(-0.03f, 0.3f)
                curveToRelative(0.49f, 0.16f, 0.95f, 0.37f, 1.38f, 0.63f)
                arcTo(3f, 3f, 0f, false, false, 21f, 11f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.16f, 0.01f, 0.33f, 0.04f, 0.48f)
                curveToRelative(0.46f, -0.19f, 0.95f, -0.33f, 1.46f, -0.4f)
                verticalLineTo(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4.8f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(15.71f, 18f)
                horizontalLineToRelative(4.79f)
                close()
            }
        }.build()
        return _DecimalArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _DecimalArrowLeft24: ImageVector? = null
