package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunity12: ImageVector
    get() {
        if (_PeopleCommunity12 != null) {
            return _PeopleCommunity12!!
        }
        _PeopleCommunity12 = ImageVector.Builder(
            name = "PeopleCommunity12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 3.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveToRelative(-2f, 2.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(11f, 4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(5.25f, 6f)
                curveTo(4.56f, 6f, 4f, 6.56f, 4f, 7.25f)
                verticalLineTo(8.5f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(7.25f)
                curveTo(8f, 6.56f, 7.44f, 6f, 6.75f, 6f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(3f, 7.25f)
                curveToRelative(0f, -0.29f, 0.05f, -0.56f, 0.15f, -0.82f)
                lineToRelative(-1.23f, 0.33f)
                curveToRelative(-0.66f, 0.18f, -1.06f, 0.87f, -0.88f, 1.53f)
                lineToRelative(0.2f, 0.73f)
                arcToRelative(2f, 2f, 0f, false, false, 2.44f, 1.41f)
                horizontalLineToRelative(0.02f)
                curveTo(3.26f, 9.9f, 3f, 9.23f, 3f, 8.5f)
                verticalLineTo(7.25f)
                close()
                moveTo(9f, 8.5f)
                curveToRelative(0f, 0.73f, -0.26f, 1.4f, -0.7f, 1.93f)
                horizontalLineToRelative(0.02f)
                arcToRelative(2f, 2f, 0f, false, false, 2.45f, -1.41f)
                lineToRelative(0.19f, -0.73f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.88f, -1.53f)
                lineToRelative(-1.23f, -0.33f)
                curveToRelative(0.1f, 0.26f, 0.15f, 0.53f, 0.15f, 0.82f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _PeopleCommunity12!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity12: ImageVector? = null
