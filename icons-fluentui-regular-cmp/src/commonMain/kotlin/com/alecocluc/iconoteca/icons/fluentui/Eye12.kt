package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eye12: ImageVector
    get() {
        if (_Eye12 != null) {
            return _Eye12!!
        }
        _Eye12 = ImageVector.Builder(
            name = "Eye12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.97f, 6.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.32f)
                curveToRelative(-0.01f, 0.03f, 0f, 0f, 0f, 0f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, 0.06f, -0.16f)
                lineToRelative(0.18f, -0.38f)
                arcTo(5.15f, 5.15f, 0f, false, true, 6f, 3f)
                arcToRelative(5.15f, 5.15f, 0f, false, true, 4.96f, 3.3f)
                lineToRelative(0.02f, 0.1f)
                lineToRelative(0.02f, 0.1f)
                reflectiveCurveToRelative(0.08f, 0.33f, -0.34f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.31f)
                lineToRelative(-0.01f, -0.02f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -0.17f, -0.38f)
                arcTo(4.15f, 4.15f, 0f, false, false, 6f, 4f)
                arcToRelative(4.15f, 4.15f, 0f, false, false, -4.02f, 2.64f)
                verticalLineToRelative(0.02f)
                close()
                moveTo(6f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(5f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _Eye12!!
    }

@Suppress("ObjectPropertyName")
private var _Eye12: ImageVector? = null
