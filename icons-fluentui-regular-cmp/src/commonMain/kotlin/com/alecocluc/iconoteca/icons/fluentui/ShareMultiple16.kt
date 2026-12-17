package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareMultiple16: ImageVector
    get() {
        if (_ShareMultiple16 != null) {
            return _ShareMultiple16!!
        }
        _ShareMultiple16 = ImageVector.Builder(
            name = "ShareMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.8f, 9.46f)
                curveToRelative(0.06f, 0.03f, 0.13f, 0.04f, 0.2f, 0.04f)
                curveToRelative(0.12f, 0f, 0.25f, -0.04f, 0.34f, -0.13f)
                lineToRelative(3.5f, -3.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.74f)
                lineToRelative(-3.5f, -3.25f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, -0.54f, -0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, 0.46f)
                verticalLineToRelative(1.52f)
                curveTo(6.05f, 4.34f, 6f, 8.95f, 6f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.88f, 0.32f)
                curveToRelative(0.1f, -0.11f, 1.44f, -1.6f, 3.62f, -1.8f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.2f, 0.12f, 0.38f, 0.3f, 0.46f)
                close()
                moveTo(11.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                curveToRelative(-1.67f, 0f, -2.95f, 0.64f, -3.79f, 1.22f)
                curveTo(7.56f, 6.55f, 8.5f, 5f, 11f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-0.85f)
                lineToRelative(2.27f, 2.1f)
                lineToRelative(-2.27f, 2.1f)
                verticalLineTo(7f)
                close()
                moveTo(8f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 5.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 12f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.45f, -2f)
                curveToRelative(0.06f, -0.27f, -0.17f, -0.5f, -0.45f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.23f, -0.58f, 0.5f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.42f, 1f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 9.5f)
                verticalLineToRelative(-4f)
                curveTo(5f, 4.67f, 5.67f, 4f, 6.5f, 4f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
                moveToRelative(-5f, 2f)
                curveToRelative(-0.6f, 0.46f, -1f, 1.18f, -1f, 2f)
                verticalLineToRelative(2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 14f)
                horizontalLineToRelative(2f)
                curveToRelative(0.82f, 0f, 1.54f, -0.4f, 2f, -1f)
                horizontalLineToRelative(-4f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 9.5f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ShareMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _ShareMultiple16: ImageVector? = null
