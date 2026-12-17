package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunity16: ImageVector
    get() {
        if (_PeopleCommunity16 != null) {
            return _PeopleCommunity16!!
        }
        _PeopleCommunity16 = ImageVector.Builder(
            name = "PeopleCommunity16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(1f, 3.5f)
                curveTo(5.67f, 7f, 5f, 7.67f, 5f, 8.5f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-2.44f, 0.97f)
                curveToRelative(-0.04f, 0.17f, -0.06f, 0.35f, -0.06f, 0.53f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.13f, 0.46f, 2.14f, 1.21f, 2.87f)
                lineToRelative(-0.1f, 0.03f)
                arcToRelative(3f, 3f, 0f, false, true, -3.67f, -2.12f)
                lineToRelative(-0.39f, -1.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, -1.84f)
                lineToRelative(1.95f, -0.52f)
                close()
                moveToRelative(6.73f, 5.9f)
                arcTo(3.99f, 3.99f, 0f, false, false, 12f, 11f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.18f, -0.02f, -0.36f, -0.06f, -0.53f)
                lineToRelative(1.95f, 0.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 1.84f)
                lineToRelative(-0.39f, 1.45f)
                arcToRelative(3f, 3f, 0f, false, true, -3.77f, 2.09f)
                close()
                moveTo(1f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _PeopleCommunity16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity16: ImageVector? = null
