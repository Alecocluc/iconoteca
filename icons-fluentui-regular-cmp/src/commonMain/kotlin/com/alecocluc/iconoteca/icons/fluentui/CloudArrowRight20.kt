package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudArrowRight20: ImageVector
    get() {
        if (_CloudArrowRight20 != null) {
            return _CloudArrowRight20!!
        }
        _CloudArrowRight20 = ImageVector.Builder(
            name = "CloudArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.65f, 6.25f)
                curveTo(14.4f, 3.92f, 12.82f, 2f, 10f, 2f)
                curveTo(7.18f, 2f, 5.59f, 3.9f, 5.35f, 6.25f)
                horizontalLineTo(5.1f)
                arcTo(3.34f, 3.34f, 0f, false, false, 2f, 9.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 13f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.02f, -0.34f, 0.08f, -0.68f, 0.17f, -1f)
                horizontalLineTo(5.28f)
                arcTo(2.33f, 2.33f, 0f, false, true, 3f, 9.62f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 2.28f, -2.37f)
                horizontalLineToRelative(0.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.9f)
                curveTo(6.55f, 4.32f, 7.89f, 3f, 10f, 3f)
                curveToRelative(2.1f, 0f, 3.45f, 1.32f, 3.65f, 3.35f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0.9f)
                horizontalLineToRelative(0.07f)
                curveToRelative(1f, 0f, 1.84f, 0.66f, 2.15f, 1.6f)
                curveToRelative(0.42f, 0.3f, 0.8f, 0.65f, 1.12f, 1.06f)
                lineToRelative(0.01f, -0.29f)
                arcToRelative(3.33f, 3.33f, 0f, false, false, -3.28f, -3.37f)
                horizontalLineToRelative(-0.07f)
                close()
                moveTo(13.5f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(2.35f, 4.85f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(14.29f, 14f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                close()
            }
        }.build()
        return _CloudArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowRight20: ImageVector? = null
