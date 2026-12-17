package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleCommunity16: ImageVector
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
                moveTo(8f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(5.5f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(4f, 8.5f)
                curveToRelative(0f, -0.18f, 0.02f, -0.36f, 0.06f, -0.53f)
                lineToRelative(-1.95f, 0.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.06f, 1.84f)
                lineToRelative(0.39f, 1.45f)
                arcToRelative(3f, 3f, 0f, false, false, 3.77f, 2.09f)
                curveToRelative(-0.26f, -0.26f, -0.5f, -0.55f, -0.68f, -0.88f)
                arcToRelative(2f, 2f, 0f, false, true, -2.12f, -1.47f)
                lineTo(2f, 10.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, -0.61f)
                lineTo(4f, 9.02f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(6.89f, 5.4f)
                arcToRelative(3.2f, 3.2f, 0f, false, true, -0.1f, -0.03f)
                curveToRelative(0.26f, -0.26f, 0.5f, -0.55f, 0.68f, -0.88f)
                arcToRelative(2f, 2f, 0f, false, false, 2.12f, -1.47f)
                lineToRelative(0.4f, -1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, -0.61f)
                lineTo(12f, 9.02f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.18f, -0.02f, -0.36f, -0.06f, -0.53f)
                lineToRelative(1.95f, 0.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, 1.84f)
                lineToRelative(-0.39f, 1.45f)
                arcToRelative(3f, 3f, 0f, false, true, -3.67f, 2.12f)
                close()
                moveTo(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(10f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-2f, 1f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(6.5f, 7f)
                curveTo(5.67f, 7f, 5f, 7.67f, 5f, 8.5f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(6f, 8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(11f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _PeopleCommunity16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity16: ImageVector? = null
