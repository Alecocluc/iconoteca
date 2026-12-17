package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProductionCheckmark20: ImageVector
    get() {
        if (_ProductionCheckmark20 != null) {
            return _ProductionCheckmark20!!
        }
        _ProductionCheckmark20 = ImageVector.Builder(
            name = "ProductionCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(6.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0.5f, 3f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(2f, 12f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, 3.33f, 1.78f)
                arcTo(5.47f, 5.47f, 0f, false, false, 14f, 9f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(3.02f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
                moveToRelative(8f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.23f, 0.03f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.93f, 1.68f)
                arcTo(1f, 1f, 0f, false, true, 10f, 11f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(13f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.85f, -1.85f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                close()
            }
        }.build()
        return _ProductionCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _ProductionCheckmark20: ImageVector? = null
