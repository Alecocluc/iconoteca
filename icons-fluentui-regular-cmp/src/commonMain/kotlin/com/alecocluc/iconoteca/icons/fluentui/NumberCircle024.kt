package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle024: ImageVector
    get() {
        if (_NumberCircle024 != null) {
            return _NumberCircle024!!
        }
        _NumberCircle024 = ImageVector.Builder(
            name = "NumberCircle024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 17f, 0f)
                close()
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
                moveTo(9.75f, 12f)
                curveToRelative(0f, -1.26f, 0.18f, -2.3f, 0.56f, -3f)
                curveToRelative(0.35f, -0.64f, 0.86f, -1f, 1.69f, -1f)
                reflectiveCurveToRelative(1.34f, 0.36f, 1.69f, 1f)
                curveToRelative(0.38f, 0.7f, 0.56f, 1.74f, 0.56f, 3f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -0.56f, 3f)
                curveToRelative(-0.35f, 0.64f, -0.86f, 1f, -1.69f, 1f)
                reflectiveCurveToRelative(-1.34f, -0.36f, -1.69f, -1f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -0.56f, -3f)
                close()
                moveTo(12f, 6.5f)
                curveToRelative(-1.42f, 0f, -2.41f, 0.7f, -3f, 1.78f)
                arcTo(7.92f, 7.92f, 0f, false, false, 8.25f, 12f)
                curveToRelative(0f, 1.36f, 0.2f, 2.7f, 0.75f, 3.72f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3f, 1.78f)
                curveToRelative(1.42f, 0f, 2.41f, -0.7f, 3f, -1.78f)
                curveToRelative(0.56f, -1.02f, 0.75f, -2.36f, 0.75f, -3.72f)
                curveToRelative(0f, -1.36f, -0.2f, -2.7f, -0.75f, -3.72f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -3f, -1.78f)
                close()
            }
        }.build()
        return _NumberCircle024!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle024: ImageVector? = null
