package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentArrowDownOff20: ImageVector
    get() {
        if (_DocumentArrowDownOff20 != null) {
            return _DocumentArrowDownOff20!!
        }
        _DocumentArrowDownOff20 = ImageVector.Builder(
            name = "DocumentArrowDownOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.25f, -1.24f)
                arcTo(2f, 2f, 0f, false, true, 14f, 18f)
                horizontalLineTo(9.74f)
                curveToRelative(0.26f, -0.3f, 0.48f, -0.64f, 0.66f, -1f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.3f)
                lineTo(5f, 5.7f)
                verticalLineToRelative(3.32f)
                curveToRelative(-0.34f, 0.03f, -0.68f, 0.1f, -1f, 0.19f)
                verticalLineTo(4.7f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(5.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.1f, 0.1f, 0.21f, 0.15f, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(6f, 15.29f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(5.09f, -10f)
                curveToRelative(0.4f, 0f, 0.78f, 0.16f, 1.06f, 0.44f)
                lineToRelative(3.91f, 3.91f)
                curveToRelative(0.28f, 0.28f, 0.44f, 0.67f, 0.44f, 1.06f)
                verticalLineToRelative(6.47f)
                lineToRelative(-1f, -1f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -0.64f, 0.24f)
                lineToRelative(-0.71f, -0.71f)
                arcTo(2f, 2f, 0f, false, true, 6f, 2f)
                horizontalLineToRelative(4.59f)
                close()
                moveTo(11f, 6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.3f)
                lineTo(11f, 3.2f)
                verticalLineToRelative(3.3f)
                close()
            }
        }.build()
        return _DocumentArrowDownOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentArrowDownOff20: ImageVector? = null
