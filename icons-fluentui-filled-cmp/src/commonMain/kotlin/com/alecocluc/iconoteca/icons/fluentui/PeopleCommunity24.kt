package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunity24: ImageVector
    get() {
        if (_PeopleCommunity24 != null) {
            return _PeopleCommunity24!!
        }
        _PeopleCommunity24 = ImageVector.Builder(
            name = "PeopleCommunity24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 6.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                close()
                moveTo(5f, 5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-9.75f, 6f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(3.75f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(-2.64f, 0.98f)
                curveToRelative(-0.07f, 0.24f, -0.11f, 0.5f, -0.11f, 0.77f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 1.72f, 0.8f, 3.26f, 2.03f, 4.27f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -5.76f, -3.1f)
                lineTo(2.06f, 15f)
                curveToRelative(-0.25f, -0.94f, 0.3f, -1.9f, 1.24f, -2.14f)
                lineToRelative(3.31f, -0.9f)
                close()
                moveToRelative(8.86f, 8.8f)
                arcToRelative(5.49f, 5.49f, 0f, false, false, 2.03f, -4.28f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.27f, -0.04f, -0.53f, -0.11f, -0.77f)
                lineToRelative(3.31f, 0.89f)
                arcTo(1.75f, 1.75f, 0f, false, true, 21.94f, 15f)
                lineToRelative(-0.71f, 2.65f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -5.76f, 3.11f)
                close()
            }
        }.build()
        return _PeopleCommunity24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity24: ImageVector? = null
