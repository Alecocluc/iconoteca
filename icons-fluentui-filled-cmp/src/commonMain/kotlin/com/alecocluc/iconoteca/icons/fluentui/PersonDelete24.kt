package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonDelete24: ImageVector
    get() {
        if (_PersonDelete24 != null) {
            return _PersonDelete24!!
        }
        _PersonDelete24 = ImageVector.Builder(
            name = "PersonDelete24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-5.48f, 2f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, 0.6f, 7.8f)
                curveToRelative(-0.8f, 0.13f, -1.68f, 0.2f, -2.62f, 0.2f)
                curveToRelative(-2.89f, 0f, -5.13f, -0.66f, -6.7f, -2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.16f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15.01f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.77f)
                close()
                moveToRelative(3.07f, 0.97f)
                lineToRelative(-0.07f, 0.05f)
                lineToRelative(-0.05f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.57f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(1.77f, 1.77f)
                lineToRelative(-1.76f, 1.77f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.57f)
                lineToRelative(0.06f, 0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0.12f, 0.56f, 0f)
                lineToRelative(0.07f, -0.06f)
                lineToRelative(1.77f, -1.76f)
                lineToRelative(1.77f, 1.77f)
                lineToRelative(0.07f, 0.05f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0.12f, 0.57f, 0f)
                lineToRelative(0.07f, -0.05f)
                lineToRelative(0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.57f)
                lineToRelative(-0.05f, -0.07f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(1.77f, -1.77f)
                lineToRelative(0.06f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.57f)
                lineToRelative(-0.06f, -0.07f)
                lineToRelative(-0.07f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.57f, 0f)
                lineToRelative(-0.07f, 0.05f)
                lineToRelative(-1.77f, 1.77f)
                lineToRelative(-1.77f, -1.77f)
                lineToRelative(-0.07f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, -0.05f)
                lineToRelative(-0.08f, 0.05f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _PersonDelete24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonDelete24: ImageVector? = null
