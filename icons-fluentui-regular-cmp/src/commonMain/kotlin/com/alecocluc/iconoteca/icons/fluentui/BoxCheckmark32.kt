package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoxCheckmark32: ImageVector
    get() {
        if (_BoxCheckmark32 != null) {
            return _BoxCheckmark32!!
        }
        _BoxCheckmark32 = ImageVector.Builder(
            name = "BoxCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.62f, 2.55f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.24f, 0f)
                lineTo(4.08f, 6.51f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 9.55f)
                verticalLineToRelative(12.9f)
                curveToRelative(0f, 1.35f, 0.83f, 2.56f, 2.08f, 3.04f)
                lineToRelative(10.3f, 3.96f)
                curveToRelative(0.82f, 0.31f, 1.7f, 0.38f, 2.56f, 0.2f)
                arcToRelative(9.04f, 9.04f, 0f, false, true, -1.65f, -2f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -0.19f, -0.07f)
                lineToRelative(-5.24f, -2.01f)
                horizontalLineToRelative(-0.01f)
                lineTo(4.8f, 23.61f)
                curveToRelative(-0.48f, -0.18f, -0.8f, -0.65f, -0.8f, -1.17f)
                verticalLineToRelative(-13f)
                lineToRelative(11f, 4.24f)
                verticalLineToRelative(5.18f)
                arcToRelative(9.04f, 9.04f, 0f, false, true, 2f, -2.58f)
                verticalLineToRelative(-2.6f)
                lineToRelative(11f, -4.23f)
                verticalLineToRelative(6.06f)
                curveToRelative(0.76f, 0.5f, 1.43f, 1.12f, 2f, 1.82f)
                verticalLineToRelative(-7.8f)
                curveToRelative(0f, -1.34f, -0.83f, -2.55f, -2.08f, -3.03f)
                lineToRelative(-10.3f, -3.96f)
                close()
                moveTo(15.1f, 4.42f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.8f, 0f)
                lineTo(26.2f, 8f)
                lineTo(22.5f, 9.43f)
                lineTo(12.29f, 5.5f)
                lineToRelative(2.81f, -1.08f)
                close()
                moveTo(9.5f, 6.57f)
                lineToRelative(10.21f, 3.93f)
                lineTo(16f, 11.93f)
                lineTo(5.79f, 8f)
                lineTo(9.5f, 6.57f)
                close()
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-0.72f, 11.03f)
                lineToRelative(5.25f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _BoxCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _BoxCheckmark32: ImageVector? = null
