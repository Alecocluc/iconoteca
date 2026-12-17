package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AgentsAdd24: ImageVector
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
                moveTo(12.65f, 3f)
                curveToRelative(-0.3f, 0.37f, -0.53f, 0.8f, -0.68f, 1.26f)
                lineToRelative(-0.35f, 1.12f)
                horizontalLineToRelative(0.02f)
                lineToRelative(-4.13f, 13f)
                curveToRelative(-0.15f, 0.48f, -0.02f, 0.97f, 0.47f, 1.08f)
                curveToRelative(0.19f, 0.05f, 0.36f, 0f, 0.5f, -0.08f)
                curveToRelative(0.2f, -0.12f, 0.36f, -0.3f, 0.43f, -0.54f)
                lineToRelative(4.5f, -14.12f)
                arcToRelative(2.47f, 2.47f, 0f, false, true, 3.56f, -1.4f)
                lineToRelative(0.02f, 0.01f)
                curveToRelative(0.37f, 0.21f, 0.69f, 0.52f, 0.9f, 0.9f)
                lineToRelative(3.83f, 6.65f)
                curveToRelative(0.2f, 0.35f, 0.3f, 0.76f, 0.3f, 1.16f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -8.07f, 0.82f)
                lineToRelative(2.29f, -7.24f)
                curveToRelative(0.15f, -0.5f, 0.02f, -1f, -0.48f, -1.12f)
                curveToRelative(-0.5f, -0.12f, -0.8f, 0.27f, -0.93f, 0.67f)
                lineTo(10.34f, 19.3f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, -3.56f, 1.38f)
                lineToRelative(-0.02f, -0.01f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, -0.9f, -0.94f)
                lineTo(2.24f, 13.1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.03f, -2.2f)
                lineToRelative(3.9f, -6.77f)
                curveToRelative(0.08f, -0.14f, 0.17f, -0.26f, 0.27f, -0.38f)
                horizontalLineToRelative(-0.01f)
                arcTo(2.25f, 2.25f, 0f, false, true, 8.1f, 3f)
                horizontalLineToRelative(4.54f)
                close()
            }
        }.build()
        return _AgentsAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _AgentsAdd24: ImageVector? = null
