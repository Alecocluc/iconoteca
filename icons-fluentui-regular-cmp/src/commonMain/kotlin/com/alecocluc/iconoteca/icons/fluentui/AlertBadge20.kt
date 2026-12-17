package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertBadge20: ImageVector
    get() {
        if (_AlertBadge20 != null) {
            return _AlertBadge20!!
        }
        _AlertBadge20 = ImageVector.Builder(
            name = "AlertBadge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(1.09f, 0f, 2.11f, 0.28f, 3f, 0.77f)
                curveToRelative(-0.26f, 0.23f, -0.47f, 0.5f, -0.64f, 0.8f)
                arcTo(5.16f, 5.16f, 0f, false, false, 10f, 3f)
                arcToRelative(4.9f, 4.9f, 0f, false, false, -4.98f, 4.38f)
                lineTo(5f, 7.6f)
                verticalLineTo(11.5f)
                lineToRelative(-0.04f, 0.2f)
                lineTo(4f, 14f)
                horizontalLineToRelative(12f)
                lineToRelative(-0.96f, -2.3f)
                lineToRelative(-0.04f, -0.2f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, 1f, -0.17f)
                verticalLineToRelative(3.57f)
                lineToRelative(0.92f, 2.22f)
                arcToRelative(1f, 1f, 0f, false, true, 0.06f, 0.17f)
                lineToRelative(0.01f, 0.08f)
                lineToRelative(0.01f, 0.13f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, 0.97f)
                lineToRelative(-0.11f, 0.02f)
                lineTo(16f, 15f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(0.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineTo(15f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.26f, -0.03f)
                lineToRelative(-0.13f, -0.04f)
                arcToRelative(1f, 1f, 0f, false, true, -0.6f, -1.05f)
                lineToRelative(0.02f, -0.13f)
                lineToRelative(0.05f, -0.13f)
                lineTo(4f, 11.4f)
                verticalLineTo(7.57f)
                arcTo(5.9f, 5.9f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(1.5f, 13f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(0.15f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.36f, 1.34f)
                lineToRelative(0.14f, 0.01f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(15f)
                close()
                moveToRelative(1.7f, -10.89f)
                arcTo(2f, 2f, 0f, false, true, 15f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, -1.8f, 1.11f)
                close()
            }
        }.build()
        return _AlertBadge20!!
    }

@Suppress("ObjectPropertyName")
private var _AlertBadge20: ImageVector? = null
