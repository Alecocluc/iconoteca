package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSync24: ImageVector
    get() {
        if (_PersonSync24 != null) {
            return _PersonSync24!!
        }
        _PersonSync24 = ImageVector.Builder(
            name = "PersonSync24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(8f, 1f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveTo(2f, 15.25f)
                curveTo(2f, 14.01f, 3f, 13f, 4.25f, 13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.32f, 0f, 0.62f, 0.07f, 0.89f, 0.18f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -1.36f, 6.2f)
                arcTo(7.9f, 7.9f, 0f, false, true, 8f, 20f)
                curveToRelative(-6f, 0f, -6f, -4.5f, -6f, -4.5f)
                verticalLineToRelative(-0.25f)
                close()
                moveToRelative(10f, 2.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -11f, 0f)
                close()
                moveToRelative(8.5f, -3.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.03f, 0.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.59f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.33f, -0.4f)
                verticalLineToRelative(-0.55f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(15f, 19.95f)
                verticalLineToRelative(0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.91f, 0.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.77f, 0.65f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.18f, 0.19f)
                close()
            }
        }.build()
        return _PersonSync24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSync24: ImageVector? = null
