package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.MoveToInbox: ImageVector
    get() {
        if (_MoveToInbox != null) {
            return _MoveToInbox!!
        }
        _MoveToInbox = ImageVector.Builder(
            name = "MoveToInbox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 11f)
                horizontalLineToRelative(-3.56f)
                curveToRelative(-0.36f, 0f, -0.68f, 0.19f, -0.86f, 0.5f)
                curveToRelative(-0.52f, 0.9f, -1.47f, 1.5f, -2.58f, 1.5f)
                reflectiveCurveToRelative(-2.06f, -0.6f, -2.58f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.86f, -0.5f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(-4.21f, -4f)
                horizontalLineTo(13f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineTo(9.21f)
                curveToRelative(-0.45f, 0f, -0.67f, 0.54f, -0.35f, 0.85f)
                lineToRelative(2.79f, 2.79f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0f)
                lineToRelative(2.79f, -2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, -0.85f)
                close()
            }
        }.build()
        return _MoveToInbox!!
    }

@Suppress("ObjectPropertyName")
private var _MoveToInbox: ImageVector? = null
