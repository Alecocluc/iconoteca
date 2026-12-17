package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetArrow20: ImageVector
    get() {
        if (_TargetArrow20 != null) {
            return _TargetArrow20!!
        }
        _TargetArrow20 = ImageVector.Builder(
            name = "TargetArrow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.96f, 5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 0.55f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.36f, 0.15f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(-1.35f, 1.35f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(12f, 7.29f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.85f, 0.35f)
                verticalLineTo(5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.2f, 0f, 0.38f, 0.12f, 0.46f, 0.3f)
                close()
                moveTo(16.3f, 6f)
                horizontalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.7f)
                lineToRelative(-1f, 1f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.3f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(1.32f, 1.52f)
                arcToRelative(8f, 8f, 0f, true, true, -5.12f, -5.13f)
                lineToRelative(-0.81f, 0.81f)
                arcTo(7.02f, 7.02f, 0f, false, false, 3f, 10f)
                arcToRelative(7f, 7f, 0f, true, false, 13.8f, -1.68f)
                lineToRelative(0.8f, -0.8f)
                close()
                moveTo(14.9f, 9f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, -4.9f, 6f)
                arcToRelative(5f, 5f, 0f, true, true, 1f, -9.9f)
                verticalLineToRelative(1.03f)
                arcTo(4f, 4f, 0f, true, false, 13.87f, 9f)
                horizontalLineToRelative(1.03f)
                close()
            }
        }.build()
        return _TargetArrow20!!
    }

@Suppress("ObjectPropertyName")
private var _TargetArrow20: ImageVector? = null
