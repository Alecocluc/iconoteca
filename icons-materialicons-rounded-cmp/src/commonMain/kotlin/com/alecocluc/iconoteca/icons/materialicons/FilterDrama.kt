package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FilterDrama: ImageVector
    get() {
        if (_FilterDrama != null) {
            return _FilterDrama!!
        }
        _FilterDrama = ImageVector.Builder(
            name = "FilterDrama",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.35f, 10.04f)
                arcTo(7.49f, 7.49f, 0f, false, false, 12f, 4f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -6.64f, 4.04f)
                arcTo(5.996f, 5.996f, 0f, false, false, 0f, 14f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                horizontalLineToRelative(13f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                curveToRelative(0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f)
                close()
                moveTo(19f, 18f)
                horizontalLineTo(6.17f)
                curveToRelative(-2.09f, 0f, -3.95f, -1.53f, -4.15f, -3.61f)
                arcToRelative(3.998f, 3.998f, 0f, false, true, 7.89f, -1.22f)
                curveToRelative(0.1f, 0.48f, 0.5f, 0.83f, 0.98f, 0.83f)
                curveToRelative(0.61f, 0f, 1.11f, -0.55f, 0.99f, -1.15f)
                arcToRelative(5.987f, 5.987f, 0f, false, false, -4.29f, -4.63f)
                curveToRelative(1.1f, -1.46f, 2.89f, -2.37f, 4.89f, -2.2f)
                curveToRelative(2.88f, 0.25f, 5.01f, 2.82f, 5.01f, 5.71f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.37f)
                curveToRelative(1.45f, 0f, 2.79f, 0.97f, 3.07f, 2.4f)
                curveToRelative(0.39f, 1.91f, -1.08f, 3.6f, -2.93f, 3.6f)
                close()
            }
        }.build()
        return _FilterDrama!!
    }

@Suppress("ObjectPropertyName")
private var _FilterDrama: ImageVector? = null
