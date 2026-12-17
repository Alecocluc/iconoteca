package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseSearch24: ImageVector
    get() {
        if (_DatabaseSearch24 != null) {
            return _DatabaseSearch24!!
        }
        _DatabaseSearch24 = ImageVector.Builder(
            name = "DatabaseSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 10f)
                curveToRelative(4.42f, 0f, 8f, -1.8f, 8f, -4f)
                reflectiveCurveToRelative(-3.58f, -4f, -8f, -4f)
                reflectiveCurveToRelative(-8f, 1.8f, -8f, 4f)
                reflectiveCurveToRelative(3.58f, 4f, 8f, 4f)
                close()
                moveToRelative(6.33f, 0.17f)
                curveToRelative(0.59f, -0.3f, 1.17f, -0.67f, 1.67f, -1.12f)
                verticalLineToRelative(3.2f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -4.02f, -1.23f)
                curveToRelative(0.86f, -0.21f, 1.65f, -0.5f, 2.35f, -0.85f)
                close()
                moveTo(11f, 16.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 3.83f, 5.24f)
                curveToRelative(-0.88f, 0.17f, -1.83f, 0.26f, -2.83f, 0.26f)
                curveToRelative(-4.42f, 0f, -8f, -1.8f, -8f, -4f)
                verticalLineTo(9.05f)
                curveToRelative(0.5f, 0.45f, 1.08f, 0.83f, 1.67f, 1.12f)
                curveToRelative(1.7f, 0.85f, 3.94f, 1.33f, 6.33f, 1.33f)
                curveToRelative(0.96f, 0f, 1.9f, -0.08f, 2.78f, -0.22f)
                arcTo(5.5f, 5.5f, 0f, false, false, 11f, 16.5f)
                close()
                moveToRelative(5.5f, 4.5f)
                curveToRelative(0.97f, 0f, 1.87f, -0.3f, 2.6f, -0.83f)
                lineToRelative(2.62f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.61f, -2.61f)
                arcTo(4.5f, 4.5f, 0f, true, false, 16.5f, 21f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
            }
        }.build()
        return _DatabaseSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseSearch24: ImageVector? = null
