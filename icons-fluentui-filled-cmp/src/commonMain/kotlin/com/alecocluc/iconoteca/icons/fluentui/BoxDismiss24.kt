package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoxDismiss24: ImageVector
    get() {
        if (_BoxDismiss24 != null) {
            return _BoxDismiss24!!
        }
        _BoxDismiss24 = ImageVector.Builder(
            name = "BoxDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.4f, 2.51f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.8f, 0f)
                lineToRelative(-2.2f, 0.9f)
                lineTo(18f, 7.12f)
                lineToRelative(3.37f, -1.3f)
                curveToRelative(-0.14f, -0.12f, -0.3f, -0.2f, -0.46f, -0.28f)
                lineToRelative(-7.5f, -3.04f)
                close()
                moveTo(22f, 7.2f)
                lineToRelative(-9.25f, 3.58f)
                verticalLineToRelative(2.3f)
                arcTo(6.48f, 6.48f, 0f, false, true, 22f, 12.8f)
                verticalLineTo(7.19f)
                close()
                moveToRelative(-10.75f, 3.58f)
                verticalLineToRelative(4.94f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 3.58f)
                verticalLineToRelative(2.4f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.66f, -0.2f)
                lineToRelative(-7.5f, -3.04f)
                curveTo(2.43f, 18.18f, 2f, 17.54f, 2f, 16.83f)
                verticalLineTo(7.19f)
                lineToRelative(9.25f, 3.58f)
                close()
                moveTo(2.63f, 5.83f)
                lineTo(12f, 9.45f)
                lineToRelative(3.92f, -1.52f)
                lineToRelative(-9.55f, -3.7f)
                lineTo(3.1f, 5.54f)
                curveToRelative(-0.17f, 0.07f, -0.32f, 0.16f, -0.46f, 0.28f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _BoxDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _BoxDismiss24: ImageVector? = null
