package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunity20: ImageVector
    get() {
        if (_PeopleCommunity20 != null) {
            return _PeopleCommunity20!!
        }
        _PeopleCommunity20 = ImageVector.Builder(
            name = "PeopleCommunity20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-4.95f, 8f)
                curveToRelative(-0.03f, 0.16f, -0.05f, 0.33f, -0.05f, 0.5f)
                verticalLineTo(14f)
                curveToRelative(0f, 1.53f, 0.69f, 2.9f, 1.77f, 3.81f)
                lineToRelative(-0.17f, 0.05f)
                arcToRelative(4f, 4f, 0f, false, true, -4.9f, -2.82f)
                lineToRelative(-0.65f, -2.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, -1.84f)
                lineTo(5.05f, 10f)
                close()
                moveToRelative(8.18f, 7.81f)
                arcTo(4.99f, 4.99f, 0f, false, false, 15f, 14f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.17f, -0.02f, -0.34f, -0.05f, -0.5f)
                lineToRelative(2.94f, 0.78f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 1.84f)
                lineToRelative(-0.64f, 2.42f)
                arcToRelative(4f, 4f, 0f, false, true, -5.07f, 2.77f)
                close()
                moveTo(16.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-13f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(4f, 5f)
                curveTo(6.67f, 9f, 6f, 9.67f, 6f, 10.5f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _PeopleCommunity20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity20: ImageVector? = null
