package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AgentsAdd24: ImageVector
    get() {
        if (_AgentsAdd24 != null) {
            return _AgentsAdd24!!
        }
        _AgentsAdd24 = ImageVector.Builder(
            name = "AgentsAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(18f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(19f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(11.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.38f)
                lineToRelative(-3.9f, 6.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.73f)
                lineTo(7.16f, 19f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 1.74f, -0.17f)
                lineToRelative(4.5f, -14.12f)
                arcToRelative(2.47f, 2.47f, 0f, false, true, 4.49f, -0.48f)
                lineToRelative(3.82f, 6.64f)
                curveToRelative(0.2f, 0.35f, 0.3f, 0.76f, 0.3f, 1.16f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, -1.83f, -0.82f)
                lineTo(16.59f, 5f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, -1.76f, 0.18f)
                lineTo(10.34f, 19.3f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, -4.48f, 0.43f)
                lineTo(2.24f, 13.1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.03f, -2.2f)
                lineToRelative(3.9f, -6.77f)
                curveTo(6.57f, 3.43f, 7.3f, 3f, 8.12f, 3f)
                horizontalLineToRelative(3.13f)
                close()
            }
        }.build()
        return _AgentsAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _AgentsAdd24: ImageVector? = null
