package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.MedicationLiquid: ImageVector
    get() {
        if (_MedicationLiquid != null) {
            return _MedicationLiquid!!
        }
        _MedicationLiquid = ImageVector.Builder(
            name = "MedicationLiquid",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveTo(2f, 21f)
                horizontalLineToRelative(14f)
                verticalLineTo(6f)
                horizontalLineTo(2f)
                verticalLineToRelative(15f)
                close()
                moveToRelative(3f, -9f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(12f)
                horizontalLineTo(13f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(15f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(15f, -6f)
                curveToRelative(-1.68f, 0f, -3f, 1.76f, -3f, 4f)
                curveToRelative(0f, 1.77f, 0.83f, 3.22f, 2f, 3.76f)
                verticalLineTo(21f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7.24f)
                curveToRelative(1.17f, -0.54f, 2f, -1.99f, 2f, -3.76f)
                curveToRelative(0f, -2.24f, -1.32f, -4f, -3f, -4f)
                close()
            }
        }.build()
        return _MedicationLiquid!!
    }

@Suppress("ObjectPropertyName")
private var _MedicationLiquid: ImageVector? = null
