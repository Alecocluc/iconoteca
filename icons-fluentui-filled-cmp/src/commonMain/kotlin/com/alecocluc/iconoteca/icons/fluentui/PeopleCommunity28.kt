package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunity28: ImageVector
    get() {
        if (_PeopleCommunity28 != null) {
            return _PeopleCommunity28!!
        }
        _PeopleCommunity28 = ImageVector.Builder(
            name = "PeopleCommunity28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(2f, 9.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(22.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-11.75f, 7f)
                curveTo(9.78f, 13f, 9f, 13.78f, 9f, 14.75f)
                verticalLineTo(20f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                verticalLineToRelative(-5.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(8f, 14.75f)
                lineToRelative(-4.7f, 1.26f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.24f, 2.15f)
                lineToRelative(0.84f, 3.14f)
                arcTo(5f, 5f, 0f, false, false, 10f, 24.46f)
                arcTo(5.99f, 5.99f, 0f, false, true, 8f, 20f)
                verticalLineToRelative(-5.25f)
                close()
                moveToRelative(10.01f, 9.71f)
                arcToRelative(5.02f, 5.02f, 0f, false, false, 7.1f, -3.16f)
                lineToRelative(0.83f, -3.14f)
                curveToRelative(0.25f, -0.94f, -0.3f, -1.9f, -1.23f, -2.15f)
                lineTo(20f, 14.75f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.77f, -0.77f, 3.36f, -1.99f, 4.46f)
                close()
            }
        }.build()
        return _PeopleCommunity28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity28: ImageVector? = null
