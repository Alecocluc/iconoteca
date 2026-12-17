package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eye16: ImageVector
    get() {
        if (_Eye16 != null) {
            return _Eye16!!
        }
        _Eye16 = ImageVector.Builder(
            name = "Eye16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.98f, 8.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.36f)
                curveToRelative(-0.44f, -0.11f, -0.36f, -0.6f, -0.36f, -0.6f)
                lineToRelative(0.01f, -0.07f)
                lineToRelative(0.05f, -0.14f)
                arcTo(6.7f, 6.7f, 0f, false, true, 3.2f, 6.19f)
                curveTo(4.1f, 5.08f, 5.6f, 4f, 8f, 4f)
                reflectiveCurveToRelative(3.9f, 1.09f, 4.8f, 2.18f)
                arcToRelative(6.7f, 6.7f, 0f, false, true, 1.18f, 2.17f)
                verticalLineToRelative(0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.96f, 0.26f)
                lineTo(13f, 8.6f)
                arcToRelative(3.05f, 3.05f, 0f, false, false, -0.2f, -0.52f)
                arcToRelative(5.7f, 5.7f, 0f, false, false, -0.78f, -1.26f)
                arcTo(4.96f, 4.96f, 0f, false, false, 8f, 5f)
                curveToRelative(-2.04f, 0f, -3.29f, 0.91f, -4.03f, 1.82f)
                arcTo(5.7f, 5.7f, 0f, false, false, 3f, 8.6f)
                verticalLineToRelative(0.02f)
                close()
                moveTo(8f, 7f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(6.5f, 9.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
            }
        }.build()
        return _Eye16!!
    }

@Suppress("ObjectPropertyName")
private var _Eye16: ImageVector? = null
